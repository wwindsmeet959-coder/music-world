.class public final LV1/U2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LV1/j4;

.field public final synthetic f:La0/p;


# direct methods
.method public constructor <init>(LV1/j4;La0/p;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/U2;->e:LV1/j4;

    iput-object p2, p0, LV1/U2;->f:La0/p;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LV1/U2;

    iget-object v1, p0, LV1/U2;->e:LV1/j4;

    iget-object v2, p0, LV1/U2;->f:La0/p;

    invoke-direct {v0, v1, v2, p2}, LV1/U2;-><init>(LV1/j4;La0/p;Lu2/d;)V

    iput-object p1, v0, LV1/U2;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/U2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/U2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/U2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/U2;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, LV1/U2;->e:LV1/j4;

    iget-boolean p1, p1, LV1/j4;->w:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, LV1/U2;->f:La0/p;

    :try_start_0
    invoke-virtual {p1}, La0/p;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_0
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
