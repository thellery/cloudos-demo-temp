import axios from "axios";

let logoutHandler = null;

export const setLogoutHandler = ( fn ) =>
{
	logoutHandler = fn;
};

const axiosClient = axios.create( {
	baseURL: "/api",
} );

axiosClient.interceptors.request.use( ( config ) =>
{
	const token = localStorage.getItem( "accessToken" );

	if ( token )
	{
		// console.log( "Attaching token to request: '" + token + "'" );
		config.headers.Authorization = `Bearer ${token}`;
	}

	return config;
} );

axiosClient.interceptors.response.use(
	( response ) => response.data,
	( error ) => Promise.reject( error )
);

axiosClient.interceptors.response.use(
	( response ) => response,
	async ( error ) =>
	{
		const originalRequest = error.config;

		if ( error.response?.status === 401 && !originalRequest._retry )
		{
			originalRequest._retry = true;

			try
			{
				const refreshToken = localStorage.getItem( "refreshToken" );

				const res = await axiosClient.post( "/auth/refresh", {
					refreshToken,
				} );

				debugger;

				localStorage.setItem( "accessToken", res.accessToken );
				localStorage.setItem( "refreshToken", res.refreshToken );

				axiosClient.defaults.headers.common[
					"Authorization"
				] = `Bearer ${res.accessToken}`;

				return axiosClient( originalRequest );

			} catch ( refreshError )
			{
				if ( logoutHandler )
				{
					logoutHandler();
				}

				return Promise.reject( refreshError );
			}
		}
		// else if ( error.response?.status === 403 && !originalRequest._retry )
		// {
		// 	originalRequest._retry = true;

		// 	return axiosClient( originalRequest );
		// }

		return Promise.reject( error );
	}
);

const createFormParams = ( paramsObj ) =>
{
	const params = new URLSearchParams();
	for ( const key in paramsObj )
	{
		params.append( key, paramsObj[key] );
	}
	return params;
};

const includeFormHeader = ( options ) =>
{
	options = options || {};
	const headers = options.headers || {};
	options.headers = {
		...headers,
		"Content-Type": "application/x-www-form-urlencoded"
	}
	return options;
}

axiosClient.postForm = ( url, params, options ) =>
{
	return axiosClient.post( url, createFormParams( params ), includeFormHeader( options ) );
}

axiosClient.patchForm = ( url, params, options ) =>
{
	return axiosClient.patch( url, createFormParams( params ), includeFormHeader( options ) );
}

export default axiosClient;
