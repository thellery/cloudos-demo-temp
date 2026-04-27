import React, { useEffect } from "react";
import { useSystem } from "../../application/SystemContext";
import { useDesktop } from "../../../desktop/application/DesktopContext";
import { Box, CircularProgress, Typography, Button } from "@mui/material";
import DashboardContent from "./DashboardContent";

export default function DashboardLoader ()
{
	const { state: systemState } = useSystem();
	const { state: desktopState } = useDesktop();

	useEffect( () =>
	{
		// This is an awful hack of me, I have to fix System Initalization properly to avoid this. 
		// Caused by JWT token handling not being properly implemented yet, but mainly because of sequential loading of system and desktop inproperly handling.
		// It happened only, if the system is shutted down, and restarted and the user got a new UUID, while in the client we are still using the old one causing HTTP 403 as it should cause.
		if ( desktopState.initialError && !systemState.initialError )
		{
			console.log( "Awful hack is reloading the page to fix desktop loading error because JWT token handling is not properly implemented yet." );
			window.location.reload();
		}
	}, [desktopState, systemState] );

	if ( systemState.initialLoading )
	{
		return (
			<Box sx={{ mt: 4, display: "flex", flexDirection: "column", alignItems: "center" }}>
				<CircularProgress />
				<Typography sx={{ mt: 2, opacity: 0.6 }}>Loading system…</Typography>
			</Box>
		);
	}

	if ( desktopState.initialLoading )
	{
		return (
			<Box sx={{ mt: 4, display: "flex", flexDirection: "column", alignItems: "center" }}>
				<CircularProgress />
				<Typography sx={{ mt: 2, opacity: 0.6 }}>Loading desktop…</Typography>
			</Box>
		);
	}

	if ( systemState.initialError )
	{
		return (
			<Box sx={{ mt: 4, display: "flex", flexDirection: "column", alignItems: "center" }}>
				<Typography color="error">Failed to load system: {systemState.initialError}</Typography>
			</Box>
		);
	}

	if ( desktopState.initialError )
	{
		return (
			<Box sx={{ mt: 4, display: "flex", flexDirection: "column", alignItems: "center" }}>
				<Typography color="error">Failed to load desktop: {desktopState.initialError}</Typography>
			</Box>
		);
	}

	return <DashboardContent />
}
