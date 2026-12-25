.class public final Lh1/W;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ljava/lang/Object;

.field public e:LY2/c;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lh1/Z;

.field public h:I


# direct methods
.method public constructor <init>(Lh1/Z;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/W;->g:Lh1/Z;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/W;->f:Ljava/lang/Object;

    iget p1, p0, Lh1/W;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/W;->h:I

    iget-object p1, p0, Lh1/W;->g:Lh1/Z;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lh1/Z;->b(LD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
