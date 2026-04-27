// teamHandlers.js

import
{
	LOAD_USERS_REQUEST,
	LOAD_USERS_SUCCESS,
	LOAD_USERS_FAILURE,
	LOAD_INVITATIONS_REQUEST,
	LOAD_INVITATIONS_SUCCESS,
	LOAD_INVITATIONS_FAILURE
} from "../systemActions";

export const teamHandlers = {
	[LOAD_USERS_REQUEST]: ( draft ) =>
	{
		draft.loadingUsers = true;
		draft.errorUsers = null;
	},

	[LOAD_USERS_SUCCESS]: ( draft, action ) =>
	{
		draft.loadingUsers = false;
		draft.users = action.payload;
	},

	[LOAD_USERS_FAILURE]: ( draft, action ) =>
	{
		draft.loadingUsers = false;
		draft.errorUsers = action.error;
	},

	[LOAD_INVITATIONS_REQUEST]: ( draft ) =>
	{
		draft.loadingInvitations = true;
		draft.errorInvitations = null;
	},

	[LOAD_INVITATIONS_SUCCESS]: ( draft, action ) =>
	{
		draft.loadingInvitations = false;
		draft.invitations = action.payload;
	},

	[LOAD_INVITATIONS_FAILURE]: ( draft, action ) =>
	{
		draft.loadingInvitations = false;
		draft.errorInvitations = action.error;
	}
};
