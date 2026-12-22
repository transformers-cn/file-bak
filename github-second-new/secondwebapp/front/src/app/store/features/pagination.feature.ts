import { patchState, signalStoreFeature, withComputed, withMethods, withState } from "@ngrx/signals";

export function withPagination(pageSize = 5) {
    return signalStoreFeature (
        withState ({
            page: 1,
            pageSize,
            total: 0
        }),
        withComputed (({page, pageSize, total }) => ({
            totalPages: () => Math.max(1, Math.ceil(total() / pageSize())),
            hasPreviousPage: () => page() > 1,
            hasNextPage: () => page() < Math.ceil(total() / pageSize())
        })),
        withMethods ((store) => ({
            setTotal(total: number): void {
                patchState(store, { 
                    total, 
                    page: Math.min(
                        store.page(), 
                        Math.max(1, Math.ceil(total / store.pageSize()))
                    )
                });
            },
            nextPage(): void {
                if (store.hasNextPage()) patchState(store, { page: store.page() + 1});
            },
            previousPage(): void {
                if (store.hasPreviousPage()) patchState(store, { page: store.page() - 1});
            },
            setPage(page: number): void {
                patchState(store, { page: Math.max(1, Math.min(page, store.totalPages())) });
            }
        }))
    );
}
