import React, { useState } from "react";
import { Paper } from "@mui/material";
import FolderListItem from "./FolderListItem";
import AppList from "./AppList";
import AppSelectorDialog from "./AppSelectorDialog";

export default function FolderItem ( {
	folder,
	data,
	actions,
	openFolders,
	editingFolderId,
	dragHandleProps
} )
{
	const [dialogOpen, setDialogOpen] = useState( false );
	const [editName, setEditName] = useState( null );

	const handleAddApp = () =>
	{
		setDialogOpen( true );
	};

	const handleDialogClose = ( selectedAppId ) =>
	{
		setDialogOpen( false );

		if ( selectedAppId )
		{
			actions.addAppToFolder( folder.id, selectedAppId );
		}
	};

	return (
		<>
			<Paper
				sx={{
					p: 0,
					border: "1px solid #ccc",
					borderRadius: 2,
					overflow: "hidden"
				}}
			>
				<FolderListItem
					name={( editingFolderId === folder.id ) ? editName : folder.name}
					dragHandleProps={dragHandleProps}
					onDelete={() =>
						actions.setDeleteTarget( {
							type: "folder",
							folderId: folder.id
						} )
					}
					onStartEdit={async () =>
					{
						setEditName( folder.name );
						actions.startEditFolder( folder.id );
					}}
					isEditing={editingFolderId === folder.id}
					onNameChange={( newName ) => setEditName( newName )}
					onFinishEdit={async () =>
					{
						await actions.renameFolder( folder.id, folder.name, editName );
						setEditName( null );
						actions.finishEditFolder();
					}}
					isOpen={openFolders[folder.id]}
					onToggle={() => actions.toggleFolder( folder.id )}
					onAddApp={handleAddApp}
					addDisabled={Object.keys( data.notUsedApps || {} ).length == 0}
				/>

				{openFolders[folder.id] && (
					<AppList folder={folder} data={data} actions={actions} />
				)}
			</Paper>

			<AppSelectorDialog
				open={dialogOpen}
				onClose={handleDialogClose}
				apps={Object.values( data.notUsedApps )}
			/>
		</>
	);
}
