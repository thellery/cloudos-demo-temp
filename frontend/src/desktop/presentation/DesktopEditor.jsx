import React from "react";
import { Box, Typography, IconButton, CircularProgress, Button, Paper, Divider } from "@mui/material";
import { DragDropContext } from "@hello-pangea/dnd";
import AddIcon from "@mui/icons-material/Add";

import FolderList from "./components/FolderList";
import DeleteListItemDialog from "./components/DeleteListItemDialog";
import { useDesktop } from "../application/DesktopContext";
import EditIcon from "@mui/icons-material/Edit";

export default function DesktopEditor ()
{
	const { state, actions } = useDesktop();
	const {
		data,
		openFolders,
		editingFolderId,
		deleteTarget,
	} = state;

	const handleDragEnd = ( result ) =>
	{
		const { source, destination, draggableId, type } = result;
		if ( !destination ) return;

		if ( type === "folder" )
		{
			const newOrder = Array.from( data.folderOrder );
			newOrder.splice( source.index, 1 );
			newOrder.splice( destination.index, 0, draggableId );
			actions.moveFolder( newOrder, source.index, destination.index );
			return;
		}

		const payload = {
			sourceFolderId: source.droppableId,
			destFolderId: destination.droppableId,
			appId: draggableId,
			sourceIndex: source.index,
			destIndex: destination.index
		};

		actions.moveApp( payload );
	};

	const handleConfirmDelete = async () =>
	{
		if ( !deleteTarget ) return;

		if ( deleteTarget.type === "folder" )
		{
			await actions.deleteFolder( deleteTarget.folderId );
		} else
		{
			await actions.deleteApp( deleteTarget.folderId, deleteTarget.appId );
		}
	};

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
				<EditIcon color="primary" fontSize="large" />
				<Typography variant="h6" fontWeight={600} sx={{ ml: 1, flexGrow: 1 }}>
					Application Menu Editor
				</Typography>
				<IconButton onClick={actions.addFolder} size="small">
					<AddIcon />
				</IconButton>
			</Box>

			<Divider sx={{ mb: 2 }} />

			{/* HEADER */}
			<Box sx={{ display: "flex", alignItems: "center", mb: 1 }}>
				<Typography variant="body2" sx={{ mb: 2 }} textAlign="justify">
					Here you can configure your application menu on the bottom left corner. <br />
					New menu can be added with (+) tool in the header. Tap on menu name to change it. <br />
					Be aware if your menu does not contain any applications it will not appear.
				</Typography>
			</Box>

			{/* MAIN CONTENT */}
			<DragDropContext onDragEnd={handleDragEnd}>
				<FolderList
					data={data}
					openFolders={openFolders}
					editingFolderId={editingFolderId}
					actions={actions}
				/>
			</DragDropContext>

			{/* DELETE DIALOG */}
			<DeleteListItemDialog
				open={!!deleteTarget}
				target={deleteTarget}
				onCancel={actions.clearDeleteTarget}
				onConfirm={async () =>
				{
					await handleConfirmDelete();
					actions.clearDeleteTarget();
				}}
			/>
		</Paper >
	);
}
