export const initialData = {
	folderOrder: [],
	folders: {},
	apps: {},
	notUsedApps: {}
};

export function buildInitialOpenFolders ( data )
{
	const open = {};
	data.folderOrder.forEach( ( id ) =>
	{
		open[id] = true;
	} );
	return open;
}

export const initialState = {
	data: initialData,
	openFolders: buildInitialOpenFolders( initialData ),
	editingFolderId: null,
	deleteTarget: null,

	// CRUD loading
	loading: false,
	error: null,

	// Initial loading
	initialLoading: true,
	initialError: null
};

