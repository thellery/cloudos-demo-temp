import React from "react";
import
{
	Box,
	ListItemIcon,
	ListItemText,
	IconButton,
	TextField
} from "@mui/material";

import FolderIcon from "@mui/icons-material/Folder";
import DragIndicatorIcon from "@mui/icons-material/DragIndicator";
import DeleteIcon from "@mui/icons-material/Delete";
import AddIcon from "@mui/icons-material/Add";
import KeyboardArrowRightIcon from "@mui/icons-material/KeyboardArrowRight";
import KeyboardArrowDownIcon from "@mui/icons-material/KeyboardArrowDown";

export default function FolderListItem ( {
	name,
	dragHandleProps,
	onDelete,
	onStartEdit,
	isEditing,
	onNameChange,
	onFinishEdit,
	isOpen,
	onToggle,
	onAddApp,
	addDisabled
} )
{
	return (
		<Box
			sx={{
				display: "flex",
				alignItems: "center",
				height: 36,
				px: 1,
				backgroundColor: "grey.200",
				userSelect: "none"
			}}
		>
			<IconButton
				onClick={onToggle}
				size="small"
				sx={{ color: "inherit", mr: 0.5 }}
			>
				{isOpen ? (
					<KeyboardArrowDownIcon fontSize="small" />
				) : (
					<KeyboardArrowRightIcon fontSize="small" />
				)}
			</IconButton>

			<ListItemIcon
				sx={{ minWidth: 32, color: "inherit", cursor: "pointer" }}
				onClick={onStartEdit}
			>
				<FolderIcon />
			</ListItemIcon>

			{isEditing ? (
				<TextField
					value={name}
					onChange={( e ) => onNameChange( e.target.value )}
					onBlur={onFinishEdit}
					onKeyDown={( e ) => e.key === "Enter" && onFinishEdit()}
					size="small"
					autoFocus
					variant="standard"
					sx={{ mr: 1, width: "100%" }}
				/>
			) : (
				<ListItemText primary={name} onClick={onStartEdit} />
			)}

			<IconButton
				onClick={onDelete}
				size="small"
				sx={{ color: "inherit", mr: 1, p: 0 }}
			>
				<DeleteIcon fontSize="small" />
			</IconButton>

			<IconButton
				onClick={onAddApp}
				size="small"
				sx={{ color: "inherit", mr: 1, p: 0 }}
				disabled={addDisabled}
			>
				<AddIcon fontSize="small" />
			</IconButton>

			<IconButton
				{...dragHandleProps}
				size="small"
				sx={{ cursor: "grab", color: "inherit", p: 0 }}
			>
				<DragIndicatorIcon fontSize="small" />
			</IconButton>
		</Box >
	);
}
