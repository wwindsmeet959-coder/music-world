.class public final Ly/v0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public d:I

.field public synthetic e:Lr/W;

.field public synthetic f:J

.field public final synthetic g:LV2/c;

.field public final synthetic h:LJ/c0;

.field public final synthetic i:Ls/i;


# direct methods
.method public constructor <init>(LV2/c;LJ/c0;Ls/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/v0;->g:LV2/c;

    iput-object p2, p0, Ly/v0;->h:LJ/c0;

    iput-object p3, p0, Ly/v0;->i:Ls/i;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lr/W;

    check-cast p2, Lb0/c;

    iget-wide v0, p2, Lb0/c;->a:J

    check-cast p3, Lu2/d;

    new-instance p2, Ly/v0;

    iget-object v2, p0, Ly/v0;->g:LV2/c;

    iget-object v3, p0, Ly/v0;->h:LJ/c0;

    iget-object v4, p0, Ly/v0;->i:Ls/i;

    invoke-direct {p2, v2, v3, v4, p3}, Ly/v0;-><init>(LV2/c;LJ/c0;Ls/i;Lu2/d;)V

    iput-object p1, p2, Ly/v0;->e:Lr/W;

    iput-wide v0, p2, Ly/v0;->f:J

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {p2, p1}, Ly/v0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/v0;->d:I

    iget-object v2, p0, Ly/v0;->g:LV2/c;

    const/4 v3, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ly/v0;->e:Lr/W;

    iget-wide v8, p0, Ly/v0;->f:J

    new-instance v1, Ly/t0;

    const/4 v11, 0x0

    iget-object v7, p0, Ly/v0;->h:LJ/c0;

    iget-object v10, p0, Ly/v0;->i:Ls/i;

    move-object v6, v1

    invoke-direct/range {v6 .. v11}, Ly/t0;-><init>(LJ/c0;JLs/i;Lu2/d;)V

    invoke-static {v2, v4, v4, v1, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    iput v5, p0, Ly/v0;->d:I

    invoke-virtual {p1, p0}, Lr/W;->d(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    new-instance v0, Ly/u0;

    iget-object v1, p0, Ly/v0;->i:Ls/i;

    iget-object v5, p0, Ly/v0;->h:LJ/c0;

    invoke-direct {v0, v5, p1, v1, v4}, Ly/u0;-><init>(LJ/c0;ZLs/i;Lu2/d;)V

    invoke-static {v2, v4, v4, v0, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
