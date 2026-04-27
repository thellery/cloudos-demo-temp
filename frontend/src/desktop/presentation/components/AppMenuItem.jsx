import React from "react";
import { MenuItem, ListItemIcon, ListItemText, Box } from "@mui/material";
import { useSystem } from "../../../system/application/SystemContext";

export default function AppMenuItem ( { app, onClose } )
{
	const { actions } = useSystem();
	return (
		<MenuItem onClick={() =>
		{
			onClose();
			actions.openApp( 'desktop', app.id );
		}}>
			<ListItemIcon>
				<Box
					sx={{
						width: 14,
						height: 14,
						borderRadius: "4px",
						background: app.startColor
					}}
				/>
			</ListItemIcon>
			<ListItemText primary={app.name} />
		</MenuItem>
	);
}
