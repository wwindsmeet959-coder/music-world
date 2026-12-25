.class public final LN2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/j;


# instance fields
.field public final a:Ljava/lang/CharSequence;

.field public final b:I

.field public final c:I

.field public final d:LE2/m;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;IILD2/e;)V
    .locals 1

    const-string v0, "input"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN2/c;->a:Ljava/lang/CharSequence;

    iput p2, p0, LN2/c;->b:I

    iput p3, p0, LN2/c;->c:I

    check-cast p4, LE2/m;

    iput-object p4, p0, LN2/c;->d:LE2/m;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, LN2/b;

    invoke-direct {v0, p0}, LN2/b;-><init>(LN2/c;)V

    return-object v0
.end method
