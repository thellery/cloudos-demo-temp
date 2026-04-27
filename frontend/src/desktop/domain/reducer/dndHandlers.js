import
{
	MOVE_FOLDER_SUCCESS,
	MOVE_APP_SUCCESS,
	MOVE_FOLDER_ROLLBACK,
	MOVE_APP_ROLLBACK
} from "../desktopActions";

export const dndHandlers = {
	[MOVE_FOLDER_SUCCESS]: ( draft, action ) =>
	{
		draft.data.folderOrder = action.payload.folderOrder;
	},

	[MOVE_APP_SUCCESS]: ( draft, action ) =>
	{
		const {
			sourceFolderId,
			destFolderId,
			appId,
			sourceIndex,
			destIndex
		} = action.payload;

		const source = draft.data.folders[sourceFolderId];
		const dest = draft.data.folders[destFolderId];

		if ( sourceFolderId === destFolderId )
		{
			const apps = source.apps;
			apps.splice( sourceIndex, 1 );
			apps.splice( destIndex, 0, appId );
		} else
		{
			source.apps.splice( sourceIndex, 1 );
			dest.apps.splice( destIndex, 0, appId );
		}
	},

	[MOVE_FOLDER_ROLLBACK]: ( draft, action ) =>
	{
		draft.data.folderOrder = action.payload.previousOrder;
	},

	[MOVE_APP_ROLLBACK]: ( draft, action ) =>
	{
		const {
			previousSourceFolderId,
			previousDestFolderId,
			previousAppId,
			previousSourceIndex,
			previousDestIndex
		} = action.payload;

		const source = draft.data.folders[previousSourceFolderId];
		const dest = draft.data.folders[previousDestFolderId];

		// ugyanaz a logika, csak visszafelé
		if ( previousSourceFolderId === previousDestFolderId )
		{
			const apps = source.apps;
			apps.splice( previousDestIndex, 1 );
			apps.splice( previousSourceIndex, 0, previousAppId );
		} else
		{
			dest.apps.splice( previousDestIndex, 1 );
			source.apps.splice( previousSourceIndex, 0, previousAppId );
		}
	}
};
