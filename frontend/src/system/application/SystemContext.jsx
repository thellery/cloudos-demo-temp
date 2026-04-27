import React, { createContext, useContext, useReducer } from "react";
import { systemReducer } from "../domain/reducer";
import { initialState } from "../domain/systemState";
import * as api from "../infrastructure/systemApi";
import
{
	INIT_REQUEST,
	INIT_SUCCESS,
	INIT_FAILURE,
	OPEN_APP_SUCCESS,
	OPEN_APP_ROLLBACK,
	DELETE_ACCOUNT_REQUEST,
	DELETE_ACCOUNT_SUCCESS,
	DELETE_ACCOUNT_FAILURE,
	LOAD_USERS_REQUEST,
	LOAD_USERS_SUCCESS,
	LOAD_USERS_FAILURE,
	LOAD_INVITATIONS_REQUEST,
	LOAD_INVITATIONS_SUCCESS,
	LOAD_INVITATIONS_FAILURE,
} from "../domain/systemActions";

const SystemContext = createContext( null );

export function SystemProvider ( { children } )
{
	const [state, dispatch] = useReducer( systemReducer, initialState );

	// Init backend action

	const initSystem = async () =>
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

	React.useEffect( () =>
	{
		initSystem();
	}, [] );

	const openApp = async ( type, id ) =>
	{
		const openApp = { type, id };
		const previousOpenApp = state.data.openApp;

		dispatch( {
			type: OPEN_APP_SUCCESS,
			payload: { openApp }
		} );

		try
		{
			await api.saveOpenApp( type, id );
		} catch ( error )
		{
			dispatch( {
				type: OPEN_APP_ROLLBACK,
				payload: { previousOpenApp: previousOpenApp }
			} );
		}
	};

	const deleteAccount = async () =>
	{
		try
		{
			dispatch( { type: DELETE_ACCOUNT_REQUEST } );
			await api.deleteAccount();
			dispatch( { type: DELETE_ACCOUNT_SUCCESS } );
		} catch ( error )
		{
			dispatch( { type: DELETE_ACCOUNT_FAILURE, error: String( error ) } );
		}
	};

	const loadUsers = async () =>
	{
		dispatch( { type: LOAD_USERS_REQUEST } );
		try
		{
			const result = await api.loadUsers();
			dispatch( { type: LOAD_USERS_SUCCESS, payload: result } );
		} catch ( err )
		{
			dispatch( { type: LOAD_USERS_FAILURE, error: String( err ) } );
		}
	};

	const loadInvitations = async () =>
	{
		dispatch( { type: LOAD_INVITATIONS_REQUEST } );
		try
		{
			const result = await api.loadInvitations();
			dispatch( { type: LOAD_INVITATIONS_SUCCESS, payload: result } );
		} catch ( err )
		{
			dispatch( { type: LOAD_INVITATIONS_FAILURE, error: String( err ) } );
		}
	};

	const reinitTestData = async () =>
	{
		try
		{
			await api.reinitTestData();
		} catch ( err )
		{
			console.error( "Failed to reinit test data: ", err );
		}
	};

	const isSystemAppOpen = ( id ) =>
	{
		const app = state.data.openApp;
		return app.type === 'system' && app.id == id;
	};

	const getDesktopAppId = () =>
	{
		const app = state.data.openApp;
		return app.type === 'desktop' ? app.id : null;
	};

	const value = {
		state,
		actions: {
			initSystem,
			openApp,
			deleteAccount,
			loadUsers,
			loadInvitations,
			reinitTestData
		},
		helpers: {
			isSystemAppOpen,
			getDesktopAppId
		}
	};

	return (
		<SystemContext.Provider value={value}>
			{children}
		</SystemContext.Provider>
	);
}

export function useSystem ()
{
	const ctx = useContext( SystemContext );
	if ( !ctx )
	{
		throw new Error( "useSystem must be used within SystemProvider" );
	}
	return ctx;
}
