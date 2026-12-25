.class public final Lw/b;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lb0/d;

.field public e:[Ljava/lang/Object;

.field public f:I

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lw/c;

.field public j:I


# direct methods
.method public constructor <init>(Lw/c;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lw/b;->i:Lw/c;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw/b;->h:Ljava/lang/Object;

    iget p1, p0, Lw/b;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw/b;->j:I

    iget-object p1, p0, Lw/b;->i:Lw/c;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lw/c;->a(Lb0/d;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
