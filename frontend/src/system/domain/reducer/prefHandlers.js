import
{
	OPEN_APP_SUCCESS,
	OPEN_APP_ROLLBACK
} from "../systemActions";

export const prefHandlers = {
	[OPEN_APP_SUCCESS]: ( draft, action ) =>
	{
		draft.data.openApp = action.payload.openApp;
	},

	[OPEN_APP_ROLLBACK]: ( draft, action ) =>
	{
		draft.data.openApp = action.payload.previousOpenApp;
	}
};
