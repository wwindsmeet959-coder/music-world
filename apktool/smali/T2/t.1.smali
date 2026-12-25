.class public final LT2/t;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LD2/e;

.field public e:LE2/w;

.field public f:LC/J;

.field public synthetic g:Ljava/lang/Object;

.field public h:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/t;->g:Ljava/lang/Object;

    iget p1, p0, LT2/t;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/t;->h:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, LT2/F;->i(LT2/f;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
