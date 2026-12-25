.class public final LV1/z0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Z

.field public final synthetic g:F

.field public final synthetic h:LD2/c;

.field public final synthetic i:LK2/a;

.field public final synthetic j:LJ/c0;


# direct methods
.method public constructor <init>(ZFLD2/c;LK2/a;LJ/c0;Lu2/d;)V
    .locals 0

    iput-boolean p1, p0, LV1/z0;->f:Z

    iput p2, p0, LV1/z0;->g:F

    iput-object p3, p0, LV1/z0;->h:LD2/c;

    iput-object p4, p0, LV1/z0;->i:LK2/a;

    iput-object p5, p0, LV1/z0;->j:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, LV1/z0;

    iget-object v4, p0, LV1/z0;->i:LK2/a;

    iget-object v5, p0, LV1/z0;->j:LJ/c0;

    iget-boolean v1, p0, LV1/z0;->f:Z

    iget v2, p0, LV1/z0;->g:F

    iget-object v3, p0, LV1/z0;->h:LD2/c;

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LV1/z0;-><init>(ZFLD2/c;LK2/a;LJ/c0;Lu2/d;)V

    iput-object p1, v7, LV1/z0;->e:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/C;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/z0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/z0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/z0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/z0;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/z0;->e:Ljava/lang/Object;

    check-cast p1, Lo0/C;

    new-instance v1, LV1/y0;

    iget-object v7, p0, LV1/z0;->i:LK2/a;

    iget-object v8, p0, LV1/z0;->j:LJ/c0;

    iget-boolean v4, p0, LV1/z0;->f:Z

    iget v5, p0, LV1/z0;->g:F

    iget-object v6, p0, LV1/z0;->h:LD2/c;

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, LV1/y0;-><init>(ZFLD2/c;LK2/a;LJ/c0;)V

    iput v2, p0, LV1/z0;->d:I

    invoke-static {p1, v1, p0}, Lr/V0;->d(Lo0/C;LD2/c;Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
