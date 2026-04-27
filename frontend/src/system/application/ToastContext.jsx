import { createContext, useContext, useState, useCallback } from "react";
import { Snackbar, Alert } from "@mui/material";

const ToastContext = createContext( null );
export const useToast = () => useContext( ToastContext );

export const ToastProvider = ( { children } ) =>
{
	const [toast, setToast] = useState( {
		open: false,
		message: "",
		severity: "info",
	} );

	const showToast = useCallback( ( message, severity = "info" ) =>
	{
		setToast( { open: true, message, severity } );
	}, [] );

	const handleClose = () =>
	{
		setToast( ( prev ) => ( { ...prev, open: false } ) );
	};

	// const showAfterToast = useCallback( ( message, severity = "info" ) =>
	// {
	// 	setTrigger( ( t ) => t + 1 ); // új render
	// 	setTimeout( () =>
	// 	{
	// 		showToast( message, "success" );
	// 	}, 0 );
	// }, [showToast] );

	return (
		<ToastContext.Provider
			value={{
				success: ( msg ) => showToast( msg, "success" ),
				error: ( msg ) => showToast( msg, "error" ),
				warning: ( msg ) => showToast( msg, "warning" ),
				info: ( msg ) => showToast( msg, "info" ),

				// afterSuccess: ( msg ) => showAfterToast( msg, "success" ),
				// afterError: ( msg ) => showAfterToast( msg, "error" ),
				// afterWarning: ( msg ) => showAfterToast( msg, "warning" ),
				// afterInfo: ( msg ) => showAfterToast( msg, "info" ),
			}}
		>
			{children}

			<Snackbar
				open={toast.open}
				autoHideDuration={3000}
				onClose={handleClose}
				anchorOrigin={{ vertical: "bottom", horizontal: "right" }}
			>
				<Alert onClose={handleClose} severity={toast.severity} variant="filled">
					{toast.message}
				</Alert>
			</Snackbar>
		</ToastContext.Provider>
	);
};
