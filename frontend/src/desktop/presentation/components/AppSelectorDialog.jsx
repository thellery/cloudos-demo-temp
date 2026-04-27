import
{
	Dialog,
	DialogTitle,
	DialogContent,
	DialogActions,
	Button,
	Box,
	Typography,
	Paper,
	Autocomplete,
	TextField,
	ListItemIcon
} from "@mui/material";
import DashboardIcon from "@mui/icons-material/Dashboard";
import { useState } from "react";

export default function AppSelectorDialog ( { open, onClose, apps } )
{
	const [selected, setSelected] = useState( null );

	const handleOk = () =>
	{
		if ( selected )
		{
			onClose( selected.id );
			setSelected( null );
		}
		else
		{
			onClose( null );
		}
	};

	return (
		<Dialog open={open} onClose={() => onClose( null )} maxWidth="xs" fullWidth>
			<Paper elevation={3} sx={{ padding: 3 }}>

				<DialogTitle sx={{ p: 0, mb: 2 }}>
					<Typography variant="h5" component="div">
						Choose an application
					</Typography>
				</DialogTitle>

				<DialogContent sx={{ p: 0 }}>
					<Autocomplete
						options={apps}
						value={selected}
						onChange={( e, val ) => setSelected( val )}
						isOptionEqualToValue={( option, value ) => option.id === value.id}
						getOptionLabel={( o ) => o.name}

						renderOption={( props, option ) =>
						{
							const { key, ...rest } = props;

							return (
								<Box
									component="li"
									key={key}
									{...rest}
									sx={{
										display: "flex",
										alignItems: "center",
										gap: 1,
										paddingY: "4px"
									}}
								>
									<ListItemIcon sx={{ minWidth: 32 }}>
										<DashboardIcon sx={{ color: option.startColor }} />
									</ListItemIcon>
									{option.name}
								</Box>
							);
						}}


						renderInput={( params ) => (
							<TextField
								{...params}
								variant="outlined"
							/>
						)}
					/>
				</DialogContent>

				<DialogActions sx={{ p: 0, mt: 3 }}>
					<Button variant="outlined" onClick={() => onClose( null )}>
						Cancel
					</Button>
					<Button variant="contained" disabled={!selected} onClick={handleOk}>
						ADD
					</Button>
				</DialogActions>

			</Paper>
		</Dialog>
	);
}
