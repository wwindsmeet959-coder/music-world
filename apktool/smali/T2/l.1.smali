.class public final LT2/l;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public e:I

.field public final synthetic f:LA/A;

.field public g:LA/A;

.field public h:LT2/g;

.field public i:LU2/t;


# direct methods
.method public constructor <init>(LA/A;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/l;->f:LA/A;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/l;->d:Ljava/lang/Object;

    iget p1, p0, LT2/l;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/l;->e:I

    iget-object p1, p0, LT2/l;->f:LA/A;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LA/A;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
