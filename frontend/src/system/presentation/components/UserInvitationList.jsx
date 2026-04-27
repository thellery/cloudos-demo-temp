import React from "react";
import { List, ListItem, ListItemText, CircularProgress, Typography, Box, Paper, IconButton, Divider } from "@mui/material";
import { useSystem } from "../../application/SystemContext";
import LoadingOverlay from "./LoadingOverlay";
import StatusBadge from "./StatusBadge";
import CopyButton from "./CopyButton";
import GroupsIcon from "@mui/icons-material/Groups";
import RefreshIcon from "@mui/icons-material/Refresh";
import AddIcon from "@mui/icons-material/Add";

const STATUS_BG = {
	ACCEPTED: "#e8f5e9",  // zöldes
	PENDING: "#fff8e1",  // sárgás
	EXPIRED: "#ffebee"   // pirosas
};

const STATUS_BORDER = {
	ACCEPTED: "#c8e6c9",
	PENDING: "#ffe082",
	EXPIRED: "#ef9a9a"
};

export default function UserInvitationList ( { onRefresh } )
{
	const { state } = useSystem();
	const { invitations, loadingInvitations } = state;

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
					User Invitations
				</Typography>
				<Box>
					<IconButton onClick={() => { }} size="small">
						<AddIcon />
					</IconButton>
					<IconButton onClick={onRefresh} size="small">
						<RefreshIcon />
					</IconButton>
				</Box>
			</Box>

			<Divider sx={{ mb: 2 }} />

			<Typography variant="body2" sx={{ mb: 2 }} textAlign="justify">
				Here you can view your user invitations. <br />
				With the (+) tool you may create new one.
			</Typography>

			<Box sx={{ position: "relative" }}>
				<List
					sx={{
						border: "1px solid #ddd",
						borderRadius: 1,
						opacity: loadingInvitations ? 0.6 : 1,
						transition: "opacity 0.2s",
						overflow: 'hidden'
					}}
				>
					{invitations.map( ( inv ) => (
						<ListItem
							key={inv.id}
							divider
							sx={{
								bgcolor: STATUS_BG[inv.status],
								borderLeft: `4px solid ${STATUS_BORDER[inv.status]}`,
								transition: "background-color 0.2s"
							}}
							secondaryAction={
								inv.status === "PENDING" && (
									<CopyButton text={`${window.location.origin}/invite/${inv.id}`} />
								)
							}
						>
							<ListItemText
								primary={
									<Box
										sx={{
											display: "flex",
											alignItems: "center",
											justifyContent: "flex-start",
											width: "100%"
										}}
									>
										<Box>
											{inv.email}
										</Box>

										<Box sx={{
											ml: 4,
											display: {
												xs: "none",
												sm: "inline-flex"
											}
										}}>
											<StatusBadge status={inv.status} />
										</Box>
									</Box>
								}
								secondary={`Sent: ${new Date( inv.creationTime ).toLocaleString()}`}
							/>
						</ListItem>

					) )}
				</List>

				<LoadingOverlay loading={loadingInvitations} />
			</Box>
		</Paper >
	);
}
