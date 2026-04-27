import React from "react";
import { MenuItem, ListItemIcon, ListItemText } from "@mui/material";
import FolderIcon from "@mui/icons-material/Folder";
import AppMenuItem from "./AppMenuItem";

export default function FolderMenuItem ( { folder, apps } )
{
	return (
		<>
			<MenuItem disabled>
				<ListItemIcon>
					<FolderIcon fontSize="small" />
				</ListItemIcon>
				<ListItemText primary={folder.name} />
			</MenuItem>

			{apps.map( ( app ) => (
				<AppMenuItem key={app.id} app={app} />
			) )}
		</>
	);
}
