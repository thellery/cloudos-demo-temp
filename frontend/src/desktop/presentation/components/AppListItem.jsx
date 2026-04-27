import React from "react";
import { Box, ListItemIcon, ListItemText, IconButton } from "@mui/material";
import DashboardIcon from "@mui/icons-material/Dashboard";
import DragIndicatorIcon from "@mui/icons-material/DragIndicator";
import DeleteIcon from "@mui/icons-material/Delete";

export default function AppListItem ( {
	name,
	startColor,
	innerRef,
	draggableProps,
	dragHandleProps,
	onDelete
} )
{
	return (
		<Box
			ref={innerRef}
			{...draggableProps}
			sx={{
				display: "flex",
				alignItems: "center",
				// height: 36,
				px: 1,
				borderRadius: 1,
				background: "#f5f5f5",
				mb: 0.5,
				userSelect: "none"
			}}
		>
			<ListItemIcon sx={{ minWidth: 36 }}>
				<DashboardIcon sx={{ color: startColor }} />
			</ListItemIcon>

			<ListItemText primary={name} />

			<IconButton
				onClick={onDelete}
				size="small"
				sx={{ color: "#444", mr: 1, p: 0 }}
			>
				<DeleteIcon fontSize="small" />
			</IconButton>

			<IconButton
				{...dragHandleProps}
				size="small"
				sx={{ cursor: "grab", p: 0 }}
			>
				<DragIndicatorIcon fontSize="small" />
			</IconButton>
		</Box>
	);
}
