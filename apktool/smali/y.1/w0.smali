.class public final Ly/w0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LV2/c;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:Ls/i;

.field public final synthetic i:LJ/c0;


# direct methods
.method public constructor <init>(LV2/c;LJ/c0;Ls/i;LJ/c0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/w0;->f:LV2/c;

    iput-object p2, p0, Ly/w0;->g:LJ/c0;

    iput-object p3, p0, Ly/w0;->h:Ls/i;

    iput-object p4, p0, Ly/w0;->i:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Ly/w0;

    iget-object v4, p0, Ly/w0;->i:LJ/c0;

    iget-object v1, p0, Ly/w0;->f:LV2/c;

    iget-object v2, p0, Ly/w0;->g:LJ/c0;

    iget-object v3, p0, Ly/w0;->h:Ls/i;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Ly/w0;-><init>(LV2/c;LJ/c0;Ls/i;LJ/c0;Lu2/d;)V

    iput-object p1, v6, Ly/w0;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/C;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/w0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/w0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/w0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/w0;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ly/w0;->e:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Lo0/C;

    new-instance v6, Ly/v0;

    iget-object p1, p0, Ly/w0;->f:LV2/c;

    iget-object v1, p0, Ly/w0;->g:LJ/c0;

    iget-object v4, p0, Ly/w0;->h:Ls/i;

    const/4 v7, 0x0

    invoke-direct {v6, p1, v1, v4, v7}, Ly/v0;-><init>(LV2/c;LJ/c0;Ls/i;Lu2/d;)V

    new-instance v7, Lr/p0;

    iget-object p1, p0, Ly/w0;->i:LJ/c0;

    const/4 v1, 0x4

    invoke-direct {v7, p1, v1}, Lr/p0;-><init>(LJ/c0;I)V

    iput v3, p0, Ly/w0;->d:I

    sget-object p1, Lr/V0;->a:Lr/O;

    new-instance v8, Lr/W;

    invoke-direct {v8, v5}, Lr/W;-><init>(LP0/b;)V

    new-instance p1, Lr/F0;

    const/4 v9, 0x0

    move-object v4, p1

    invoke-direct/range {v4 .. v9}, Lr/F0;-><init>(Lo0/C;LD2/f;LD2/c;Lr/W;Lu2/d;)V

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object v2
.end method
