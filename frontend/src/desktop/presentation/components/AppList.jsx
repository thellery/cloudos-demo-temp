import React from "react";
import { Box, Typography } from "@mui/material";
import { Droppable, Draggable } from "@hello-pangea/dnd";
import AppListItem from "./AppListItem";

export default function AppList ( { folder, data, actions } )
{
	return (
		<Droppable droppableId={folder.id} type="app">
			{( provided ) => (
				<Box
					ref={provided.innerRef}
					{...provided.droppableProps}
					sx={{
						minHeight: folder.apps.length === 0 ? 20 : 50,
						p: folder.apps.length === 0 ? 0.5 : 1,
						mt: 1,
						display: "flex",
						flexDirection: "column",
						gap: 1,
						pl: 1,
						userSelect: "none"
					}}
				>
					{folder.apps.length === 0 && (
						<Typography variant="body2" sx={{ opacity: 0.4, pl: 1 }}>
							Drop the applications here or use (+) to add a new one
						</Typography>
					)}

					{folder.apps.map( ( appId, index ) =>
					{
						const app = data.apps[appId];

						return (
							<Draggable key={app.id} draggableId={app.id} index={index}>
								{( provided ) => (
									<AppListItem
										name={app.name}
										startColor={app.startColor}
										innerRef={provided.innerRef}
										draggableProps={provided.draggableProps}
										dragHandleProps={provided.dragHandleProps}
										onDelete={() =>
											actions.setDeleteTarget( {
												type: "app",
												folderId: folder.id,
												appId: app.id
											} )
										}
									/>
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
