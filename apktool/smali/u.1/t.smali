.class public final Lu/t;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lu/w;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lu/w;IILu2/d;)V
    .locals 0

    iput-object p1, p0, Lu/t;->d:Lu/w;

    iput p2, p0, Lu/t;->e:I

    iput p3, p0, Lu/t;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lu/t;

    iget v0, p0, Lu/t;->e:I

    iget v1, p0, Lu/t;->f:I

    iget-object v2, p0, Lu/t;->d:Lu/w;

    invoke-direct {p1, v2, v0, v1, p2}, Lu/t;-><init>(Lu/w;IILu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lr/X;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lu/t;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lu/t;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lu/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lu/t;->d:Lu/w;

    iget v0, p0, Lu/t;->e:I

    iget v1, p0, Lu/t;->f:I

    invoke-virtual {p1, v0, v1}, Lu/w;->i(II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
