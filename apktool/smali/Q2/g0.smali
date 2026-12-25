.class public final LQ2/g0;
.super LQ2/B;
.source "SourceFile"


# instance fields
.field public final h:Lu2/d;


# direct methods
.method public constructor <init>(Lu2/i;LD2/e;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, p1, v0, v1}, LQ2/B;-><init>(Lu2/i;ZI)V

    invoke-static {p2, p0, p0}, Ld1/S;->h(LD2/e;Lu2/d;Lu2/d;)Lu2/d;

    move-result-object p1

    iput-object p1, p0, LQ2/g0;->h:Lu2/d;

    return-void
.end method


# virtual methods
.method public final V()V
    .locals 2

    iget-object v0, p0, LQ2/g0;->h:Lu2/d;

    :try_start_0
    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v0

    sget-object v1, Lq2/y;->a:Lq2/y;

    invoke-static {v1, v0}, LV2/a;->j(Ljava/lang/Object;Lu2/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v1

    invoke-virtual {p0, v1}, LQ2/a;->resumeWith(Ljava/lang/Object;)V

    throw v0
.end method
