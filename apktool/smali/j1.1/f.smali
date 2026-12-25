.class public final Lj1/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Ljava/util/LinkedHashSet;

.field public static final f:LI0/E;


# instance fields
.field public final a:Lu3/v;

.field public final b:LD2/e;

.field public final c:LA/z;

.field public final d:Lq2/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    sput-object v0, Lj1/f;->e:Ljava/util/LinkedHashSet;

    new-instance v0, LI0/E;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    sput-object v0, Lj1/f;->f:LI0/E;

    return-void
.end method

.method public constructor <init>(Lu3/v;LA/z;)V
    .locals 2

    sget-object v0, Lj1/d;->e:Lj1/d;

    const-string v1, "fileSystem"

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj1/f;->a:Lu3/v;

    iput-object v0, p0, Lj1/f;->b:LD2/e;

    iput-object p2, p0, Lj1/f;->c:LA/z;

    new-instance p1, Lj1/e;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lj1/e;-><init>(Lj1/f;I)V

    invoke-static {p1}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object p1

    iput-object p1, p0, Lj1/f;->d:Lq2/n;

    return-void
.end method
