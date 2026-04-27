import axiosClient from "../../api/axiosClient";

export const authApi = {
	login: ( email, password ) =>
		axiosClient.post( "/auth/login", { email, password } ),

	refresh: ( refreshToken ) =>
		axiosClient.post( "/auth/refresh", { refreshToken } ),

	logout: () =>
		axiosClient.post( "/auth/logout" ),
};
