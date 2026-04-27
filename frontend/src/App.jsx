import { Routes, Route, useNavigate } from "react-router-dom";
import { Suspense, lazy } from "react";
import NavigationProvider from "./system/application/NavigationProvider";
import AuthenticationInitializer from "./system/application/AuthenticationInitializer";

const Login = lazy( () => import( "./pages/Login" ) );
const Register = lazy( () => import( "./pages/Register" ) );
const InvitationAccept = lazy( () => import( "./pages/InvitationAccept" ) );
const Dashboard = lazy( () => import( "./pages/Dashboard" ) );
import { Box, CircularProgress } from "@mui/material";
import LoadingOverlay from "./system/presentation/components/LoadingOverlay";

export default function App ()
{
	return (
		<>
			<NavigationProvider />
			<AuthenticationInitializer />

			<Suspense fallback={<LoadingOverlay loading={true} />}>
				<Routes>
					<Route path="/login" element={<Login />} />
					<Route path="/register" element={<Register />} />
					<Route path="/invite/accept" element={<InvitationAccept />} />
					<Route path="/dashboard" element={<Dashboard />} />
				</Routes>
			</Suspense>
		</>
	);
}
