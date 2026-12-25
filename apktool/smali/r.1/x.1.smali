.class public final Lr/x;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LD2/e;

.field public e:Lo0/A;

.field public f:LE2/v;

.field public g:Ln3/a;

.field public h:Lo0/s;

.field public i:F

.field public synthetic j:Ljava/lang/Object;

.field public k:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lr/x;->j:Ljava/lang/Object;

    iget p1, p0, Lr/x;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/x;->k:I

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, Lr/F;->b(Lo0/A;JILD0/a;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
