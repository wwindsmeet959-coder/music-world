.class public final LK/w;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/w;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/w;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/w;->c:LK/w;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    invoke-virtual {p3}, LJ/H0;->D()V

    return-void
.end method
