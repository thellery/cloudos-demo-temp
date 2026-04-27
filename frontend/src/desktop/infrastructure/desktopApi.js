import { v4 as uuid } from "uuid";
import axiosClient from "../../api/axiosClient"

function delay ( ms )
{
	return new Promise( ( resolve ) => setTimeout( resolve, ms ) );
}

export async function loadInitialData ()
{
	const mainMenu = await axiosClient.get( "/desktop/menu" );
	const result = {
		folderOrder: [],
		folders: {},
		apps: {}
	};
	mainMenu.applicationMenus.forEach( menu =>
	{
		result.folderOrder.push( menu.id );
		const folder = {
			id: menu.id,
			name: menu.name,
			apps: menu.applications.map( app => app.id )
		};
		result.folders[folder.id] = folder;
		menu.applications.forEach( app => { result.apps[app.id] = { ...app } } );
	} );
	return result;
}

export async function loadApps ()
{
	const notUsedApps = await axiosClient.get( "/desktop/apps" );
	return notUsedApps;
}

export async function addFolder ()
{
	const menu = await axiosClient.postForm( "/desktop/menu/" );
	return {
		id: menu.id,
		name: menu.name,
		apps: []
	};
}

export async function deleteFolder ( folderId )
{
	return axiosClient.delete( `/desktop/menu/${folderId}` );
}

export async function renameFolder ( folderId, newName )
{
	return axiosClient.patchForm( `/desktop/menu/${folderId}`, { name: newName } );
}

export async function addApp ( folderId, appId )
{
	return axiosClient.post( `/desktop/menu/${folderId}/app/${appId}` );
}

export async function deleteApp ( folderId, appId )
{
	return axiosClient.delete( `/desktop/menu/${folderId}/app/${appId}` );
}

export async function moveFolder ( folderOrder, srcIndex, dstIndex )
{
	axiosClient.postForm( '/desktop/menu/move', { srcIndex, dstIndex } );
	return { folderOrder };
}

export async function moveApp ( srcFolderId, dstFolderId, srcIndex, dstIndex )
{
	return axiosClient.postForm( '/desktop/menu/moveapp', { srcMenuId: srcFolderId, dstMenuId: dstFolderId, srcIndex, dstIndex } );
}