.class public final LT2/s;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LE2/w;

.field public e:LA/c;

.field public synthetic f:Ljava/lang/Object;

.field public g:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/s;->f:Ljava/lang/Object;

    iget p1, p0, LT2/s;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/s;->g:I

    const/4 p1, 0x0

    invoke-static {p1, p0}, LT2/F;->j(LT2/f;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
