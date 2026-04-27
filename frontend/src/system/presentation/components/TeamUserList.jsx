import React from "react";
import { List, ListItem, ListItemText, CircularProgress, Typography, Box, Paper, Divider, IconButton } from "@mui/material";
import { useSystem } from "../../application/SystemContext";
import LoadingOverlay from "./LoadingOverlay";
import GroupsIcon from "@mui/icons-material/Groups";
import RefreshIcon from "@mui/icons-material/Refresh";

export default function TeamUserList ( { onRefresh } )
{
	const { state } = useSystem();
	const { users, loadingUsers } = state;

	return (
		<Paper
			elevation={3}
			sx={{
				maxWidth: 600,
				mx: "auto",
				mt: 0,
				p: 3,
				borderRadius: 2
			}}
		>
			<Box sx={{ display: "flex", alignItems: "center", gap: 1, mb: 2 }}>
				<GroupsIcon color="primary" fontSize="large" />
				<Typography variant="h6" fontWeight={600} sx={{ ml: 1, flexGrow: 1 }}>
					Team Members
				</Typography>
				<IconButton onClick={onRefresh} size="small">
					<RefreshIcon />
				</IconButton>
			</Box>

			<Divider sx={{ mb: 2 }} />

			<Typography variant="body2" sx={{ mb: 2 }} textAlign="justify">
				Here you can view your team members
			</Typography>

			<Box sx={{ position: "relative" }}>
				<List
					sx={{
						border: "1px solid #ddd",
						borderRadius: 1,
						opacity: loadingUsers ? 0.4 : 1,
						transition: "opacity 0.2s"
					}}
				>
					{users.map( ( u ) => (
						<ListItem key={u.id} divider>
							<ListItemText primary={u.name} secondary={u.email} />
						</ListItem>
					) )}
				</List>

				<LoadingOverlay loading={loadingUsers} />
			</Box>
		</Paper>
	);
}
