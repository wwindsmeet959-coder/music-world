.class public final Lu/s;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lu/w;

.field public e:Lp/j0;

.field public f:LD2/e;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lu/w;

.field public i:I


# direct methods
.method public constructor <init>(Lu/w;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lu/s;->h:Lu/w;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lu/s;->g:Ljava/lang/Object;

    iget p1, p0, Lu/s;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lu/s;->i:I

    iget-object p1, p0, Lu/s;->h:Lu/w;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lu/w;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
