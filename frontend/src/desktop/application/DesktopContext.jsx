import React, { createContext, useContext, useReducer } from "react";
import { desktopReducer } from "../domain/reducer";
import { initialState } from "../domain/desktopState";
import * as api from "../infrastructure/desktopApi";
import
{
	INIT_REQUEST,
	INIT_SUCCESS,
	INIT_FAILURE,
	ADD_FOLDER_REQUEST,
	ADD_FOLDER_SUCCESS,
	ADD_FOLDER_FAILURE,
	ADD_APP_REQUEST,
	ADD_APP_SUCCESS,
	ADD_APP_FAILURE,
	DELETE_FOLDER_REQUEST,
	DELETE_FOLDER_SUCCESS,
	DELETE_FOLDER_FAILURE,
	DELETE_APP_REQUEST,
	DELETE_APP_SUCCESS,
	DELETE_APP_FAILURE,
	MOVE_FOLDER_SUCCESS,
	MOVE_FOLDER_ROLLBACK,
	MOVE_APP_SUCCESS,
	MOVE_APP_ROLLBACK,
	RENAME_FOLDER_REQUEST,
	RENAME_FOLDER_SUCCESS,
	RENAME_FOLDER_FAILURE,
	TOGGLE_FOLDER,
	START_EDIT_FOLDER,
	FINISH_EDIT_FOLDER,
	SET_DELETE_TARGET,
	CLEAR_DELETE_TARGET,
	LOAD_APPS_REQUEST,
	LOAD_APPS_FAILURE,
	LOAD_APPS_SUCCESS
} from "../domain/desktopActions";

const DesktopContext = createContext( null );

export function DesktopProvider ( { children } )
{
	const [state, dispatch] = useReducer( desktopReducer, initialState );

	// UI-only actions

	const toggleFolder = ( folderId ) =>
		dispatch( { type: TOGGLE_FOLDER, payload: { folderId } } );

	const startEditFolder = ( folderId ) =>
		dispatch( { type: START_EDIT_FOLDER, payload: { folderId } } );

	const finishEditFolder = () => dispatch( { type: FINISH_EDIT_FOLDER } );

	const setDeleteTarget = ( target ) =>
		dispatch( { type: SET_DELETE_TARGET, payload: target } );

	const clearDeleteTarget = () => dispatch( { type: CLEAR_DELETE_TARGET } );

	// Init backend action

	const initDesktop = async () =>
	{
		try
		{
			dispatch( { type: INIT_REQUEST } );
			const data = await api.loadInitialData();
			dispatch( { type: INIT_SUCCESS, payload: data } );
		} catch ( error )
		{
			dispatch( { type: INIT_FAILURE, error: String( error ) } );
		}
	};

	const loadNotUsedApps = async () =>
	{
		try
		{
			dispatch( { type: LOAD_APPS_REQUEST } );
			const data = await api.loadApps();
			dispatch( { type: LOAD_APPS_SUCCESS, payload: data } );
		} catch ( error )
		{
			dispatch( { type: LOAD_APPS_FAILURE, error: String( error ) } );
		}
	};

	React.useEffect( () =>
	{
		( async () =>
		{
			await initDesktop();
			await loadNotUsedApps();
		} )();
	}, [] );

	// Backend-backed actions

	const addFolder = async () =>
	{
		try
		{
			dispatch( { type: ADD_FOLDER_REQUEST } );
			const folder = await api.addFolder( state.data.folderOrder.length );
			dispatch( { type: ADD_FOLDER_SUCCESS, payload: { folder } } );
			dispatch( { type: FINISH_EDIT_FOLDER } );
		} catch ( error )
		{
			dispatch( { type: ADD_FOLDER_FAILURE, error: String( error ) } );
		}
	};

	const addAppToFolder = async ( folderId, appId ) =>
	{
		try
		{
			dispatch( { type: ADD_APP_REQUEST } );
			await api.addApp( folderId, appId );
			dispatch( { type: ADD_APP_SUCCESS, payload: { folderId, appId } } );
		} catch ( error )
		{
			dispatch( { type: ADD_APP_FAILURE, error: String( error ) } );
		}
	};

	const renameFolder = async ( folderId, oldName, newName ) =>
	{
		try
		{
			dispatch( { type: RENAME_FOLDER_REQUEST } );
			await api.renameFolder( folderId, newName );
			dispatch( {
				type: RENAME_FOLDER_SUCCESS,
				payload: { folderId, newName }
			} );
		} catch ( error )
		{
			dispatch( { type: RENAME_FOLDER_FAILURE, payload: { folderId, oldName }, error: String( error ) } );
		}
	};

	const deleteFolder = async ( folderId ) =>
	{
		try
		{
			dispatch( { type: DELETE_FOLDER_REQUEST } );
			await api.deleteFolder( folderId );
			dispatch( { type: DELETE_FOLDER_SUCCESS, payload: { folderId } } );
		} catch ( error )
		{
			dispatch( { type: DELETE_FOLDER_FAILURE, error: String( error ) } );
		}
	};

	const deleteApp = async ( folderId, appId ) =>
	{
		try
		{
			dispatch( { type: DELETE_APP_REQUEST } );
			await api.deleteApp( folderId, appId );
			dispatch( { type: DELETE_APP_SUCCESS, payload: { folderId, appId } } );
		} catch ( error )
		{
			dispatch( { type: DELETE_APP_FAILURE, error: String( error ) } );
		}
	};

	const moveFolder = async ( folderOrder, srcIndex, dstIndex ) =>
	{
		const previousOrder = state.data.folderOrder;

		dispatch( {
			type: MOVE_FOLDER_SUCCESS,
			payload: { folderOrder }
		} );

		try
		{
			await api.moveFolder( folderOrder, srcIndex, dstIndex );
		} catch ( error )
		{
			dispatch( {
				type: MOVE_FOLDER_ROLLBACK,
				payload: { previousOrder }
			} );
		}
	};

	const moveApp = async ( payload ) =>
	{
		const previousPayload = {
			previousSourceFolderId: payload.sourceFolderId,
			previousDestFolderId: payload.destFolderId,
			previousAppId: payload.appId,
			previousSourceIndex: payload.sourceIndex,
			previousDestIndex: payload.destIndex
		};

		dispatch( {
			type: MOVE_APP_SUCCESS,
			payload
		} );

		try
		{
			await api.moveApp( payload.sourceFolderId, payload.destFolderId, payload.sourceIndex, payload.destIndex );
		} catch ( error )
		{
			dispatch( {
				type: MOVE_APP_ROLLBACK,
				payload: previousPayload
			} );
		}
	};

	// Helpers

	const getDesktopApp = ( id ) => 
	{
		return state.data.apps[id];
	};

	const value = {
		state,
		actions: {
			initDesktop,
			toggleFolder,
			startEditFolder,
			finishEditFolder,
			setDeleteTarget,
			clearDeleteTarget,
			addFolder,
			addAppToFolder,
			renameFolder,
			deleteFolder,
			deleteApp,
			moveFolder,
			moveApp
		},
		helpers: {
			getDesktopApp
		}
	};

	return (
		<DesktopContext.Provider value={value}>
			{children}
		</DesktopContext.Provider>
	);
}

export function useDesktop ()
{
	const ctx = useContext( DesktopContext );
	if ( !ctx )
	{
		throw new Error( "useDesktop must be used within DesktopProvider" );
	}
	return ctx;
}
