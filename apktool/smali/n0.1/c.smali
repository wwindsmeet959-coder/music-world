.class public final Ln0/c;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ln0/e;

.field public e:J

.field public f:J

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ln0/e;

.field public i:I


# direct methods
.method public constructor <init>(Ln0/e;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Ln0/c;->h:Ln0/e;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Ln0/c;->g:Ljava/lang/Object;

    iget p1, p0, Ln0/c;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ln0/c;->i:I

    const-wide/16 v3, 0x0

    iget-object v0, p0, Ln0/c;->h:Ln0/e;

    const-wide/16 v1, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Ln0/e;->J0(JJLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
