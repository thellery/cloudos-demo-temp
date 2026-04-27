import axiosClient from "../../api/axiosClient";

export const accountApi = {

	getAccount: () => axiosClient.get( "/account" ),

	updateAccount: ( data ) => axiosClient.put( "/account", data ),
};