.class public final Ly/g0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lo0/C;

.field public final synthetic f:Ly/m0;


# direct methods
.method public constructor <init>(Lo0/C;Ly/m0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/g0;->e:Lo0/C;

    iput-object p2, p0, Ly/g0;->f:Ly/m0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Ly/g0;

    iget-object v1, p0, Ly/g0;->e:Lo0/C;

    iget-object v2, p0, Ly/g0;->f:Ly/m0;

    invoke-direct {v0, v1, v2, p2}, Ly/g0;-><init>(Lo0/C;Ly/m0;Lu2/d;)V

    iput-object p1, v0, Ly/g0;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/g0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/g0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ly/g0;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    sget-object v0, LQ2/x;->g:LQ2/x;

    new-instance v1, Ly/e0;

    iget-object v2, p0, Ly/g0;->e:Lo0/C;

    iget-object v3, p0, Ly/g0;->f:Ly/m0;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, Ly/e0;-><init>(Lo0/C;Ly/m0;Lu2/d;)V

    const/4 v5, 0x1

    invoke-static {p1, v4, v0, v1, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v1, Ly/f0;

    invoke-direct {v1, v2, v3, v4}, Ly/f0;-><init>(Lo0/C;Ly/m0;Lu2/d;)V

    invoke-static {p1, v4, v0, v1, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    return-object p1
.end method
