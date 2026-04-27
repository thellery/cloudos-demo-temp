import
{
	DELETE_ACCOUNT_REQUEST,
	DELETE_ACCOUNT_SUCCESS,
	DELETE_ACCOUNT_FAILURE
} from "../systemActions";

export const accountHandlers = {
	[DELETE_ACCOUNT_REQUEST]: ( draft ) =>
	{
		draft.loading = true;
		draft.error = null;
	},

	[DELETE_ACCOUNT_SUCCESS]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = null;
	},

	[DELETE_ACCOUNT_FAILURE]: ( draft, action ) =>
	{
		draft.loading = false;
		draft.error = action.error;
	}
};
