export const initialData = {
	openApp: null,
};

export const initialState = {
	data: initialData,

	// CRUD loading
	loading: false,
	error: null,

	// Initial loading
	initialLoading: true,
	initialError: null,

	//Team data
	users: [],
	invitations: [],
	loadingInvitations: false,
	loadingUsers: false,
	errorUsers: null,
	errorInvitations: null
};

