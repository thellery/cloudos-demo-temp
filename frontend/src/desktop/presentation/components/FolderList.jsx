import React from "react";
import { Box } from "@mui/material";
import { Droppable, Draggable } from "@hello-pangea/dnd";
import FolderItem from "./FolderItem";

export default function FolderList ( { data, openFolders, editingFolderId, actions } )
{
	return (
		<Droppable droppableId="all-folders" type="folder">
			{( provided ) => (
				<Box
					ref={provided.innerRef}
					{...provided.droppableProps}
					sx={{
						display: "flex",
						flexDirection: "column",
						gap: 2,
						p: 0
					}}
				>
					{data.folderOrder.map( ( folderId, index ) =>
					{
						const folder = data.folders[folderId];

						return (
							<Draggable
								key={folder.id}
								draggableId={folder.id}
								index={index}
							>
								{( provided ) => (
									<div
										ref={provided.innerRef}
										{...provided.draggableProps}
									>
										<FolderItem
											folder={folder}
											data={data}
											actions={actions}
											openFolders={openFolders}
											editingFolderId={editingFolderId}
											dragHandleProps={provided.dragHandleProps}
										/>
									</div>
								)}
							</Draggable>
						);
					} )}

					{provided.placeholder}
				</Box>
			)}
		</Droppable>
	);
}
