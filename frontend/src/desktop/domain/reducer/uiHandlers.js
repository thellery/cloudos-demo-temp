import
{
	TOGGLE_FOLDER,
	START_EDIT_FOLDER,
	FINISH_EDIT_FOLDER,
	SET_DELETE_TARGET,
	CLEAR_DELETE_TARGET
} from "../desktopActions";

export const uiHandlers = {
	[TOGGLE_FOLDER]: ( draft, action ) =>
	{
		const { folderId } = action.payload;
		draft.openFolders[folderId] = !draft.openFolders[folderId];
	},

	[START_EDIT_FOLDER]: ( draft, action ) =>
	{
		draft.editingFolderId = action.payload.folderId;
	},

	[FINISH_EDIT_FOLDER]: ( draft ) =>
	{
		draft.editingFolderId = null;
	},

	[SET_DELETE_TARGET]: ( draft, action ) =>
	{
		draft.deleteTarget = action.payload;
	},

	[CLEAR_DELETE_TARGET]: ( draft ) =>
	{
		draft.deleteTarget = null;
	}
};
