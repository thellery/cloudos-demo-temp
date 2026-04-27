import { useEffect } from "react";
import axiosClient from "../../api/axiosClient";
import { navigate } from "../../api/navigate";

export default function AuthenticationInitializer ()
{
	useEffect( () =>
	{
		const refreshToken = localStorage.getItem( "refreshToken" );
		if ( !refreshToken )
		{
			navigate( "/login" );
			return;
		}

		axiosClient
			.post( "/auth/refresh", { refreshToken } )
			.then( ( data ) =>
			{
				localStorage.setItem( "accessToken", data.accessToken );
				localStorage.setItem( "refreshToken", data.refreshToken );

				navigate( "/dashboard" );
			} )
			.catch( ( e ) =>
			{
				console.log( e );
				localStorage.removeItem( "accessToken" );
				localStorage.removeItem( "refreshToken" );
				navigate( "/login" );
			} );
	}, [] );

	return null;
}
