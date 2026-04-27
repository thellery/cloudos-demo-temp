import { v4 as uuid } from "uuid";
import axiosClient from "../../api/axiosClient"

function delay ( ms )
{
	return new Promise( ( resolve ) => setTimeout( resolve, ms ) );
}

const initialData = {
	openApp: { type: 'system', id: 'team' }
};

export async function loadInitialData ()
{
	await delay( 400 );
	return initialData;
}

export async function saveOpenApp ( type, id )
{
	await delay( 80 );
	return { type, id };
}

export async function deleteAccount ()
{
	axiosClient.delete( '/account' );
}

export async function loadUsers ()
{
	return axiosClient.get( '/team/user/' );
}

export async function loadInvitations ()
{
	return axiosClient.get( '/team/invitation/' );
}

export async function reinitTestData ()
{
	await axiosClient.post( '/test/reinit' );
}