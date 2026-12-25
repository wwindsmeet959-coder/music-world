.class public final LF/D;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LF/F;

.field public final synthetic f:F

.field public final synthetic g:Lo/m0;


# direct methods
.method public constructor <init>(LF/F;FLo/m0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LF/D;->e:LF/F;

    iput p2, p0, LF/D;->f:F

    iput-object p3, p0, LF/D;->g:Lo/m0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LF/D;

    iget-object v0, p0, LF/D;->g:Lo/m0;

    iget-object v1, p0, LF/D;->e:LF/F;

    iget v2, p0, LF/D;->f:F

    invoke-direct {p1, v1, v2, v0, p2}, LF/D;-><init>(LF/F;FLo/m0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF/D;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF/D;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF/D;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LF/D;->d:I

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

    iget-object p1, p0, LF/D;->e:LF/F;

    iget-object p1, p1, LF/F;->c:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lo/d;

    new-instance v4, Ljava/lang/Float;

    iget p1, p0, LF/D;->f:F

    invoke-direct {v4, p1}, Ljava/lang/Float;-><init>(F)V

    iput v2, p0, LF/D;->d:I

    const/4 v6, 0x0

    const/16 v8, 0xc

    iget-object v5, p0, LF/D;->g:Lo/m0;

    move-object v7, p0

    invoke-static/range {v3 .. v8}, Lo/d;->c(Lo/d;Ljava/lang/Object;Lo/l;LD2/c;Lu2/d;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
