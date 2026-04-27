import React from "react";
import ReactDOM from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import App from "./App";
import { AuthenticationProvider } from "./system/application/AuthenticationContext";
import { ToastProvider } from "./system/application/ToastContext";

ReactDOM.createRoot( document.getElementById( "root" ) ).render(
	<React.StrictMode>
		<BrowserRouter future={{ v7_relativeSplatPath: true }}>
			<AuthenticationProvider>
				<ToastProvider>
					<App />
				</ToastProvider>
			</AuthenticationProvider>
		</BrowserRouter>
	</React.StrictMode >
);
