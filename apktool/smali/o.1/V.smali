.class public final Lo/V;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lo/m;

.field public e:Lo/i;

.field public f:LD2/c;

.field public g:LE2/w;

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lo/V;->h:Ljava/lang/Object;

    iget p1, p0, Lo/V;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lo/V;->i:I

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, Lo/e;->c(Lo/m;Lo/i;JLD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
