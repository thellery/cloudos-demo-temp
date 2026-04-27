import { createContext, useContext, useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import axiosClient, { setLogoutHandler } from "../../api/axiosClient";

const AuthContext = createContext( null );

export const useAuth = () => useContext( AuthContext );

const parseJwt = ( token ) =>
{
	try
	{
		const base64Url = token.split( "." )[1];
		const base64 = base64Url.replace( /-/g, "+" ).replace( /_/g, "/" );
		return JSON.parse( atob( base64 ) );
	} catch ( e )
	{
		return null;
	}
};

export const AuthenticationProvider = ( { children } ) =>
{
	const [user, setUser] = useState( null );
	const [loading, setLoading] = useState( true );
	const navigate = useNavigate();

	useEffect( () =>
	{
		const token = localStorage.getItem( "accessToken" );
		if ( !token )
		{
			setLoading( false );
			return;
		}

		const payload = parseJwt( token );

		if ( !payload )
		{
			setLoading( false );
			return;
		}

		axiosClient.get( "/account" )
			.then( ( res ) =>
			{
				setUser( {
					id: payload.sub,
					email: res.email,
					fullName: res.fullName,
				} );
			} )
			.catch( ( err ) =>
			{
				console.error( "Error fetching account data:", err );
			} )
			.finally( () =>
			{
				setLoading( false );
			} );
	}, [] );

	const login = ( accessToken, refreshToken ) =>
	{
		localStorage.setItem( "accessToken", accessToken );
		localStorage.setItem( "refreshToken", refreshToken );

		const payload = parseJwt( accessToken );

		setUser( {
			id: payload.sub,
			email: payload.email,
			fullName: payload.fullName,
		} );
	};

	const logout = () =>
	{
		const refreshToken = localStorage.getItem( "refreshToken" );

		if ( refreshToken )
		{
			axiosClient.post( "/auth/logout", { refreshToken } )
				.catch( () => { } );
		}

		localStorage.removeItem( "accessToken" );
		localStorage.removeItem( "refreshToken" );

		setUser( null );

		navigate( "/login" );
	};

	// Register logout handler for axiosClient
	useEffect( () =>
	{
		setLogoutHandler( logout );
	}, [] );

	const updateUser = ( updated ) =>
	{
		setUser( ( prev ) => ( {
			...prev,
			...updated,
		} ) );
	};

	return (
		<AuthContext.Provider value={{ user, loading, login, logout, updateUser }}>
			{children}
		</AuthContext.Provider>
	);
};
