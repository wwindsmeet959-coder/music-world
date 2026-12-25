.class public final Lr/e0;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:J

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lf3/d;

.field public g:I


# direct methods
.method public constructor <init>(Lf3/d;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lr/e0;->f:Lf3/d;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lr/e0;->e:Ljava/lang/Object;

    iget p1, p0, Lr/e0;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/e0;->g:I

    const-wide/16 v3, 0x0

    iget-object v0, p0, Lr/e0;->f:Lf3/d;

    const-wide/16 v1, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Lf3/d;->d(JJLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
