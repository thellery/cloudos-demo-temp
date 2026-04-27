import
{
	DELETE_APP_REQUEST,
	ADD_APP_REQUEST,
	LOAD_APPS_REQUEST,
	ADD_APP_SUCCESS,
	LOAD_APPS_SUCCESS,
	DELETE_APP_SUCCESS,
	ADD_APP_FAILURE,
	LOAD_APPS_FAILURE,
	DELETE_APP_FAILURE
} from "../desktopActions";

export const appHandlers = {
	[ADD_APP_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[ADD_APP_SUCCESS]: ( draft, action ) =>
	{
		const { folderId, appId } = action.payload;
		draft.data.apps[appId] = draft.data.notUsedApps[appId];
		delete draft.data.notUsedApps[appId];
		draft.data.folders[folderId].apps.push( appId );
		draft.loading = false;
		draft.error = null;
	},

	[ADD_APP_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	},


	[DELETE_APP_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[DELETE_APP_SUCCESS]: ( draft, action ) =>
	{
		const { folderId, appId } = action.payload;
		draft.data.folders[folderId].apps =
			draft.data.folders[folderId].apps.filter( ( id ) => id !== appId );
		draft.data.notUsedApps[appId] = draft.data.apps[appId];
		delete draft.data.apps[appId];
		draft.deleteTarget = null;
		draft.loading = false;
		draft.error = null;
	},

	[DELETE_APP_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	},

	[LOAD_APPS_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[LOAD_APPS_SUCCESS]: ( draft, action ) =>
	{
		const apps = action.payload;
		const appsMap = {};
		apps.forEach( app =>
		{
			appsMap[app.id] = app;
		} );
		draft.data.notUsedApps = appsMap;
		draft.loading = false;
		draft.error = null;
	},

	[LOAD_APPS_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	}
};
