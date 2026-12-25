.class public final Lp/h;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lp/j;


# direct methods
.method public constructor <init>(Lp/j;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lp/h;->d:Lp/j;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lp/h;

    iget-object v0, p0, Lp/h;->d:Lp/j;

    invoke-direct {p1, v0, p2}, Lp/h;-><init>(Lp/j;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lp/h;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lp/h;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lp/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lp/h;->d:Lp/j;

    iget-object v0, p1, Lp/j;->D:Ls/f;

    if-eqz v0, :cond_1

    new-instance v1, Ls/g;

    invoke-direct {v1, v0}, Ls/g;-><init>(Ls/f;)V

    iget-object v0, p1, Lp/j;->s:Ls/i;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, LV/p;->w0()LQ2/w;

    move-result-object v3

    new-instance v4, Lp/b;

    invoke-direct {v4, v0, v1, v2}, Lp/b;-><init>(Ls/i;Ls/g;Lu2/d;)V

    const/4 v0, 0x3

    invoke-static {v3, v2, v2, v4, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_0
    iput-object v2, p1, Lp/j;->D:Ls/f;

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
