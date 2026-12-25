.class public final LF1/j;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LP1/i;

.field public final synthetic f:LF1/l;

.field public final synthetic g:LQ1/g;

.field public final synthetic h:LF1/c;

.field public final synthetic i:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(LP1/i;LF1/l;LQ1/g;LF1/c;Landroid/graphics/Bitmap;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LF1/j;->e:LP1/i;

    iput-object p2, p0, LF1/j;->f:LF1/l;

    iput-object p3, p0, LF1/j;->g:LQ1/g;

    iput-object p4, p0, LF1/j;->h:LF1/c;

    iput-object p5, p0, LF1/j;->i:Landroid/graphics/Bitmap;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance p1, LF1/j;

    iget-object v4, p0, LF1/j;->h:LF1/c;

    iget-object v5, p0, LF1/j;->i:Landroid/graphics/Bitmap;

    iget-object v1, p0, LF1/j;->e:LP1/i;

    iget-object v2, p0, LF1/j;->f:LF1/l;

    iget-object v3, p0, LF1/j;->g:LQ1/g;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LF1/j;-><init>(LP1/i;LF1/l;LQ1/g;LF1/c;Landroid/graphics/Bitmap;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF1/j;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF1/j;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF1/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LF1/j;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p1, LK1/j;

    iget-object v1, p0, LF1/j;->f:LF1/l;

    iget-object v5, v1, LF1/l;->h:Ljava/util/ArrayList;

    iget-object v1, p0, LF1/j;->i:Landroid/graphics/Bitmap;

    if-eqz v1, :cond_2

    move v10, v2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    move v10, v1

    :goto_0
    iget-object v1, p0, LF1/j;->e:LP1/i;

    iget-object v9, p0, LF1/j;->h:LF1/c;

    const/4 v6, 0x0

    iget-object v8, p0, LF1/j;->g:LQ1/g;

    move-object v3, p1

    move-object v4, v1

    move-object v7, v1

    invoke-direct/range {v3 .. v10}, LK1/j;-><init>(LP1/i;Ljava/util/ArrayList;ILP1/i;LQ1/g;LF1/c;Z)V

    iput v2, p0, LF1/j;->d:I

    invoke-virtual {p1, v1, p0}, LK1/j;->b(LP1/i;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object p1
.end method
