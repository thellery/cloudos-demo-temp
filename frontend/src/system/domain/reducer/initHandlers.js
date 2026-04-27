import { INIT_REQUEST, INIT_SUCCESS, INIT_FAILURE } from "../systemActions";

export const initHandlers = {
	[INIT_REQUEST]: ( draft ) =>
	{
		draft.initialLoading = true;
		draft.initialError = null;
	},

	[INIT_SUCCESS]: ( draft, action ) =>
	{
		draft.initialLoading = false;
		draft.initialError = null;

		draft.data = action.payload;
	},

	[INIT_FAILURE]: ( draft, action ) =>
	{
		draft.initialLoading = false;
		draft.initialError = action.error;
	}
};
