import React, { useEffect } from "react";
import { Paper, Box, Typography, IconButton, Divider } from "@mui/material";
import RefreshIcon from "@mui/icons-material/Refresh";
import TeamUserList from "./components/TeamUserList";
import UserInvitationList from "./components/UserInvitationList";
import { useSystem } from "../application/SystemContext";

export default function TeamInfo ()
{
	const { actions } = useSystem();

	const handleRefresh = () =>
	{
		actions.loadUsers();
		actions.loadInvitations();
	};

	useEffect( () =>
	{
		handleRefresh();
	}, [] );

	return (

		< Box sx={{ p: 2 }
		}>
			<TeamUserList onRefresh={handleRefresh} />
			<Box sx={{ height: 24 }} />
			<UserInvitationList onRefresh={handleRefresh} />
		</Box >
	);
}
