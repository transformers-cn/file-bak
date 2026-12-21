import { patchState, signalStoreFeature, withComputed, withMethods, withState } from "@ngrx/signals";


export interface CommonState {
    loading: boolean;
    errorMessage: string | null;
    successMessage: string | null;
}

export function withCommonState() {
    return signalStoreFeature (
        withState<CommonState> ({
            loading: false,
            errorMessage: null,
            successMessage: null
        }),
        withComputed (({ loading, errorMessage, successMessage }) => ({
            busy: loading,
            hasError: () => errorMessage() != null,
            hasMessage: () => errorMessage() !=null || successMessage() != null
        })),
        withMethods ((store) => ({
            startLoading(): void {
                patchState(store, {loading: true, errorMessage: null});
            },
            stopLoading(): void {
                patchState(store, {loading: false});
            },
            setError (message: string): void {
                patchState(store, {loading: false, errorMessage: message});
            },
            setSuccess(message: string) {
                patchState(store, {loading: false, errorMessage: message, successMessage: null});
            },
            clearMessage(): void {
                patchState(store, {errorMessage: null, successMessage: null});
            }
        }))
    )
}