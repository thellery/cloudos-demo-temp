import
{
	ADD_FOLDER_SUCCESS,
	DELETE_FOLDER_SUCCESS,
	RENAME_FOLDER_SUCCESS,
	ADD_FOLDER_FAILURE,
	DELETE_FOLDER_FAILURE,
	RENAME_FOLDER_FAILURE,
	ADD_FOLDER_REQUEST,
	DELETE_FOLDER_REQUEST,
	RENAME_FOLDER_REQUEST
} from "../desktopActions";

export const folderHandlers = {
	[ADD_FOLDER_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[ADD_FOLDER_SUCCESS]: ( draft, action ) =>
	{
		const { folder } = action.payload;
		draft.data.folders[folder.id] = folder;
		draft.data.folderOrder.unshift( folder.id );
		draft.openFolders[folder.id] = true;
		draft.loading = false;
		draft.error = null;
	},

	[ADD_FOLDER_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	},

	[DELETE_FOLDER_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[DELETE_FOLDER_SUCCESS]: ( draft, action ) =>
	{
		const { folderId } = action.payload;
		const folder = draft.data.folders[folderId];
		if ( !folder ) return;

		folder.apps.forEach( appId =>
		{
			draft.data.notUsedApps[appId] = draft.data.apps[appId];
			delete draft.data.apps[appId];
		} );

		delete draft.data.folders[folderId];
		draft.data.folderOrder = draft.data.folderOrder.filter(
			( id ) => id !== folderId
		);
		delete draft.openFolders[folderId];
		draft.deleteTarget = null;
		draft.loading = false;
		draft.error = null;
	},

	[DELETE_FOLDER_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	},

	[RENAME_FOLDER_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[RENAME_FOLDER_SUCCESS]: ( draft, action ) =>
	{
		const { folderId, newName } = action.payload;
		if ( draft.data.folders[folderId] )
		{
			draft.data.folders[folderId].name = newName;
		}
		draft.loading = false;
		draft.error = null;
	},

	[RENAME_FOLDER_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	}
};
